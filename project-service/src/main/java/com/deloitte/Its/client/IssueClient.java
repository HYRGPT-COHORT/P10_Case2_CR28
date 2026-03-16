package com.deloitte.Its.client;
 
import com.deloitte.Its.dto.RemoteIssueDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
import java.util.List;
 
@FeignClient(name = "issue-service")
public interface IssueClient {
 
  @GetMapping("/api/issues/project/{projectId}")
  List<RemoteIssueDTO> getIssuesByProjectId(@PathVariable("projectId") Long projectId);
 
  @DeleteMapping("/api/issues/project/{projectId}")
  void deleteIssuesByProjectId(@PathVariable("projectId") Long projectId);
}
 