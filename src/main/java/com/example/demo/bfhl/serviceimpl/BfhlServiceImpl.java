package com.example.demo.bfhl.serviceimpl;

import com.example.demo.bfhl.dto.BfhlRequest;
import com.example.demo.bfhl.dto.BfhlResponse;
import com.example.demo.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public BfhlResponse processData(BfhlRequest request, String requestId) {

        long startTime = System.currentTimeMillis();

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();

        Set<String> unique = new LinkedHashSet<>();
        boolean containsDuplicates = false;

        int vowelCount = 0;
        int sum = 0;

        for (String item : request.getData()) {

            if (item == null || item.trim().isEmpty()) {
                continue;
            }

            item = item.trim();

            if (!unique.add(item)) {
                containsDuplicates = true;
                continue;
            }

            if (item.matches("-?\\d+")) {
                int num = Integer.parseInt(item);
                numbers.add(num);
                sum += num;

                if (num % 2 == 0) {
                    even.add(item);
                } else {
                    odd.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {
                String upper = item.toUpperCase();
                alphabets.add(upper);

                for (char ch : upper.toCharArray()) {
                    if ("AEIOU".indexOf(ch) != -1) {
                        vowelCount++;
                    }
                }

            } else {
                special.add(item);
            }
        }

        Collections.sort(numbers);

        BfhlResponse response = new BfhlResponse();

        response.setIs_success(true);
        response.setRequest_id(requestId);
        response.setOdd_numbers(odd);
        response.setEven_numbers(even);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);
        response.setSum(String.valueOf(sum));

        response.setNumber_count(numbers.size());
        response.setAlphabet_count(alphabets.size());
        response.setSpecial_character_count(special.size());
        response.setContains_duplicates(containsDuplicates);
        response.setUnique_element_count(unique.size());
        response.setVowel_count(vowelCount);

        if (!numbers.isEmpty()) {
            response.setSmallest_number(String.valueOf(numbers.get(0)));
            response.setLargest_number(String.valueOf(numbers.get(numbers.size() - 1)));
        }

        response.setProcessing_time_ms(System.currentTimeMillis() - startTime);

        return response;
    }
}