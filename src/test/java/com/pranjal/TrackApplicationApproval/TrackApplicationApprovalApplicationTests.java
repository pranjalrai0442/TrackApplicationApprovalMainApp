package com.pranjal.TrackApplicationApproval;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import com.pranjal.TrackApplicationApproval.service.TrackApplicationApprovalService;

@SpringBootTest
class TrackApplicationApprovalApplicationTests {

	@Autowired
	VectorStore vectorStore;
	
	@Autowired
	TrackApplicationApprovalService service;
	
//	@Value("classpath:policy.st")
//	Resource policyResource;
	
	
	
	
	
	@Value("classpath:policy.pdf")
	private Resource pdfreadeResource;
	
	
	
	
	
	@Test
	public void loadingdata() {
		

		PagePdfDocumentReader pdfreader=new PagePdfDocumentReader(pdfreadeResource,
				PdfDocumentReaderConfig.builder()
					.withPageTopMargin(0)
					.withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
							.withNumberOfTopTextLinesToDelete(0).build()
							)
					.build()
				);
		
		
		
		List<Document> docs = pdfreader.read();
		
		TokenTextSplitter splitter = TokenTextSplitter.builder()
		        .withChunkSize(500)
		        .build();
		
		System.out.println((service.appdetails(1002)).toString());
		
		vectorStore.add(splitter.transform(docs));
		
		
	}
	
	
	
	
	
}
