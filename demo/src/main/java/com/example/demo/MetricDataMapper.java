package com.example.demo;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MetricDataMapper {

    // TODO1 overview：每个指标一行，返回 code/name/unit/total/avgValue
    // 提示：FROM metric_data d JOIN metric_def m ON d.metric_id = m.id
    //       WHERE 日期范围；dept 不为空时再加 AND d.dept_name = #{dept}（用 <if>）
    //       GROUP BY m.code, m.name, m.unit；ORDER BY m.sort_order
    @Select("<script>" + 
    "SELECT m.code AS code, m.name AS name, m.unit AS unit, " +
    "SUM(d.value) AS total, AVG(d.value) AS avgValue " +
    "from metric_data d join metric_def m on d.metric_id = m.id " +
    "where d.stat_date>=#{startDate} and d.stat_date<=#{endDate} " +
    "<if test='dept != null and dept != \"\"'> " +
    "AND d.dept_name = #{dept} " +
    "</if> " +
    "group by  m.code, m.name, m.unit " +
    "order by m.sort_order" +
    "</script>")
    List<Map<String, Object>> overview(@Param("startDate") String startDate,
                                       @Param("endDate") String endDate,
                                       @Param("dept") String dept);

    // TODO2 trend：每天一行，返回 statDate/total
    // 提示：WHERE m.code = #{metricCode} AND 日期范围，dept 可选 <if>
    //       GROUP BY d.stat_date，ORDER BY d.stat_date
    @Select("<script>" +
    "SELECT d.stat_date AS statDate, SUM(d.value) AS total " +
    "FROM metric_data d JOIN metric_def m ON d.metric_id = m.id " +
    "WHERE m.code = #{metricCode} AND d.stat_date >= #{startDate} AND d.stat_date <= #{endDate} " +
    "<if test='dept != null and dept != \"\"'> AND d.dept_name = #{dept} </if> " +
    "GROUP BY d.stat_date " +
    "ORDER BY d.stat_date" + 
    "</script>")
    List<Map<String, Object>> trend(@Param("metricCode") String metricCode,
                                    @Param("dept") String dept,
                                    @Param("startDate") String startDate,
                                    @Param("endDate") String endDate);

    // TODO3 deptShare：每个部门一行，返回 deptName/total
    // 提示：WHERE m.code = #{metricCode} AND 日期范围
    //       GROUP BY d.dept_name，ORDER BY total DESC
    @Select("<script>" + 
    "SELECT d.dept_name AS deptName, SUM(d.value) AS total " +
    "FROM metric_data d join metric_def m on d.metric_id = m.id " +
    "WHERE m.code = #{metricCode} AND d.stat_date >= #{startDate} AND d.stat_date <= #{endDate} " +
    "GROUP BY d.dept_name " +
    "ORDER BY total DESC" +
    "</script>")
    List<Map<String, Object>> deptShare(@Param("metricCode") String metricCode,
                                        @Param("startDate") String startDate,
                                        @Param("endDate") String endDate);

    // TODO4 insertData：插入一行数据，撞唯一约束就更新 value
    // 列：metric_id, dept_name, stat_date, value，值从 MetricData 对象取
    @Insert("insert into metric_data(metric_id,dept_name,stat_date,value) values(#{metricId},#{deptName},#{statDate},#{value}) on duplicate key update value = values(value)")
    int insertData(MetricData data);
}
