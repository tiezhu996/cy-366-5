package com.generated.ldesportsbar.service.tournament;

import com.generated.ldesportsbar.mapper.OperationRecordMapper;
import com.generated.ldesportsbar.model.OperationRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OperationRecordSyncService {
  private static final Logger log = LoggerFactory.getLogger(OperationRecordSyncService.class);

  private final OperationRecordMapper operationRecordMapper;

  public OperationRecordSyncService(OperationRecordMapper operationRecordMapper) {
    this.operationRecordMapper = operationRecordMapper;
  }

  public void syncRecord(String moduleName, String status, String metric) {
    OperationRecord existing = operationRecordMapper.findByModuleName(moduleName);
    if (existing != null) {
      operationRecordMapper.updateByModuleName(moduleName, status, metric);
      log.info("Operation record updated: module={}, status={}, metric={}", moduleName, status, metric);
    } else {
      log.warn("Operation record not found for module: {}", moduleName);
    }
  }
}
