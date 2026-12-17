package web.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import web.model.entity.TestEntity;
import web.model.repository.TestEntityRepository;
import web.util.FileUtil;

import java.util.List;

@RequiredArgsConstructor
@Transactional
@Service
public class RestTestService {

    private final TestEntityRepository testEntityRepository;
    private final FileUtil fileUtil;

    // 2. DB ( RDS ) REST
    public List<TestEntity> test2( String content){
        testEntityRepository.save( TestEntity.builder().content( content ).build() );
        return testEntityRepository.findAll();
    }

    // 3. S3 (파일 업로드 ) REST
    public String test4(  MultipartFile file ){
        return fileUtil.fileUpload( file );
    }
}
