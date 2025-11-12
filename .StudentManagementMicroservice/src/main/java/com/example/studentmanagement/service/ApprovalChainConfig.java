package com.example.studentmanagement.service;

import org.springframework.stereotype.Component;

@Component
public class ApprovalChainConfig {
    private ApprovalHandler chain;

    public ApprovalChainConfig() {
        ApprovalHandler manager = new Manager();
        ApprovalHandler seniorManager = new SeniorManager();
        ApprovalHandler director = new Director();

        manager.setNextHandler(seniorManager);
        seniorManager.setNextHandler(director);
        this.chain = manager;
    }

    public ApprovalHandler getChain() {
        return chain;
    }
}
