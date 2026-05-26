package com.project.rsa.service.impl;

import com.project.rsa.dto.response.RsaResult;
import com.project.rsa.service.RsaService;
import org.springframework.stereotype.Service;

@Service
public class RsaServiceImpl implements RsaService {
    @Override
    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @Override
    public int findD(int e, int phi) {
        for (int d = 1; d < phi * 10; d++) {
            if ((d * e) % phi == 1) {
                return d;
            }
        }
        throw new IllegalArgumentException("Không tìm được D phù hợp.");
    }

    @Override
    public int findE(int phi) {
        for (int e = 2; e < phi; e++) {
            if (gcd(e, phi) == 1) {
                return e;
            }
        }
        throw new IllegalArgumentException("Không tìm được E phù hợp.");
    }

    @Override
    public boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public RsaResult generateKey(int p, int q) {
        if (!isPrime(p) || !isPrime(q)) {
            throw new IllegalArgumentException("P và Q phải là số nguyên tố.");
        }

        if (p == q) {
            throw new IllegalArgumentException("P và Q phải khác nhau.");
        }

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        int e = findE(phi);
        int d = findD(e, phi);

        return new RsaResult(e, d, n, phi);
    }
}
