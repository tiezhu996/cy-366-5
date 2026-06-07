package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.OperationRecord;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OperationRecordMapper {
  @Insert("INSERT INTO operation_records (module_name, owner_name, status, metric) " +
          "VALUES (#{name}, #{owner}, #{status}, #{metric})")
  int insert(OperationRecord record);

  @Update("UPDATE operation_records SET status = #{status}, metric = #{metric} WHERE module_name = #{name}")
  int updateByModuleName(@Param("name") String name, @Param("status") String status, @Param("metric") String metric);

  @Select("SELECT * FROM operation_records ORDER BY id")
  @Results({
    @Result(property = "key", column = "id"),
    @Result(property = "name", column = "module_name"),
    @Result(property = "owner", column = "owner_name"),
    @Result(property = "status", column = "status"),
    @Result(property = "metric", column = "metric"),
    @Result(property = "priority", column = "id", one = @One(select = "getPriorityById"))
  })
  List<OperationRecord> findAll();

  @Select("SELECT CASE WHEN id = 1 OR id = 4 THEN '高' WHEN id = 2 OR id = 5 THEN '中' ELSE '低' END FROM operation_records WHERE id = #{id}")
  String getPriorityById(@Param("id") Long id);

  @Select("SELECT * FROM operation_records WHERE module_name = #{moduleName}")
  @Results({
    @Result(property = "key", column = "id"),
    @Result(property = "name", column = "module_name"),
    @Result(property = "owner", column = "owner_name"),
    @Result(property = "status", column = "status"),
    @Result(property = "metric", column = "metric"),
    @Result(property = "priority", column = "id", one = @One(select = "getPriorityById"))
  })
  OperationRecord findByModuleName(@Param("moduleName") String moduleName);
}
