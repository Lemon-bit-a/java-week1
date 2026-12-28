package com.example.demo;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MetricDataMapper {
    @Select("<script>" + 
    "SELECT m.code AS code, m.name AS name, m.unit AS unit, " +
    "SUM(d.value) AS total, AVG(d.value) AS avgValue " +
    "from metric_data d join metric_def m on d.metric_id = m.id " +
    "where d.stat_date>=#{startDate} and d.stat_date &lt;=#{endDate} " +
    "<if test='dept != null and dept != \"\"'> " +
    "AND d.dept_name = #{dept} " +
    "</if> " +
    "group by  m.code, m.name, m.unit " +
    "order by m.sort_order" +
    "</script>")
    List<Map<String, Object>> overview(@Param("startDate") String startDate,
                                       @Param("endDate") String endDate,
                                       @Param("dept") String dept);

    @Select("<script>" +
    "SELECT DATE_FORMAT(d.stat_date, '%Y-%m-%d') AS statDate, SUM(d.value) AS total " +
    "FROM metric_data d JOIN metric_def m ON d.metric_id = m.id " +
    "WHERE m.code = #{metricCode} AND d.stat_date >= #{startDate} AND d.stat_date &lt;= #{endDate} " +
    "<if test='dept != null and dept != \"\"'> AND d.dept_name = #{dept} </if> " +
    "GROUP BY d.stat_date " +
    "ORDER BY d.stat_date" + 
    "</script>")
    List<Map<String, Object>> trend(@Param("metricCode") String metricCode,
                                    @Param("dept") String dept,
                                    @Param("startDate") String startDate,
                                    @Param("endDate") String endDate);

    @Select("<script>" + 
    "SELECT d.dept_name AS deptName, SUM(d.value) AS total " +
    "FROM metric_data d join metric_def m on d.metric_id = m.id " +
    "WHERE m.code = #{metricCode} AND d.stat_date >= #{startDate} AND d.stat_date &lt;= #{endDate} " +
    "GROUP BY d.dept_name " +
    "ORDER BY total DESC" +
    "</script>")
    List<Map<String, Object>> deptShare(@Param("metricCode") String metricCode,
                                        @Param("startDate") String startDate,
                                        @Param("endDate") String endDate);

    @Select("<script>" +
    "select d.dept_name AS deptName, SUM(d.value) AS total " +
    "from metric_data d join metric_def m on d.metric_id = m.id " +
    "where m.code = #{metricCode} and d.stat_date>=#{startDate} and d.stat_date&lt;=#{endDate} " +
    "group by d.dept_name " +
    "order by total DESC " +
    "</script>")
    List<Map<String, Object>> deptRanking(@Param("metricCode") String metricCode,
                                        @Param("startDate") String startDate,
                                        @Param("endDate") String endDate);

    @Select("<script> " +
    "select date_format(d.stat_date, '%Y-%m-%d') AS statDate, SUM(d.value) AS total " +
    "from metric_data d join metric_def m on d.metric_id = m.id " +
    "where m.code = #{metricCode} and d.dept_name = #{dept} and d.stat_date>=#{startDate} and d.stat_date&lt;=#{endDate} " +
    "group by d.stat_date " +
    "order by d.stat_date " +
    "</script>")
    List<Map<String, Object>> deptDetail(@Param("metricCode") String metricCode,
                                    @Param("dept") String dept,
                                    @Param("startDate") String startDate,
                                    @Param("endDate") String endDate);


    @Insert("insert into metric_data(metric_id,dept_name,stat_date,value) values(#{metricId},#{deptName},#{statDate},#{value}) on duplicate key update value = values(value)")
    int insertData(MetricData data);
}
