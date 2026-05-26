package com.project.rsa.service;

import com.project.rsa.dto.response.RsaResult;

public interface RsaService {
    int gcd (int a, int b);

    int findD (int e, int phi);

    int findE (int phi);

    boolean isPrime (int number);

    RsaResult generateKey (int p, int q);
}
