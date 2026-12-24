package com.salesflow.company;

import com.salesflow.company.dto.CompanyRequest;
import com.salesflow.company.dto.CompanyResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Transactional
    public CompanyResponse create(CompanyRequest request) {
        Company company = companyRepository.save(new Company(request.name()));
        return new CompanyResponse(company.getId(), company.getName(), company.getCreatedAt());
    }
}
