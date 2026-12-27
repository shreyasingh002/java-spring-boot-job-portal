package com.shreya.jobportal;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController @RequestMapping("/api/jobs")
public class JobController {
  public record Job(long id,String title,String company,String location,String skills){}
  public record Application(long jobId,String candidate,String email){}
  private final Map<Long,Job> jobs=new ConcurrentHashMap<>();
  private final List<Application> applications=Collections.synchronizedList(new ArrayList<>());
  private final AtomicLong seq=new AtomicLong();
  @GetMapping public Collection<Job> list(){ return jobs.values(); }
  @PostMapping public Job create(@RequestBody Job j){ long id=seq.incrementAndGet(); Job saved=new Job(id,j.title(),j.company(),j.location(),j.skills()); jobs.put(id,saved); return saved; }
  @PostMapping("/{id}/apply") public Application apply(@PathVariable long id,@RequestBody Application a){ Application saved=new Application(id,a.candidate(),a.email()); applications.add(saved); return saved; }
  @GetMapping("/applications") public List<Application> applications(){ return applications; }
}
