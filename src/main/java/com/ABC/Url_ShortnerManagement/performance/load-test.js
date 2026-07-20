import http from 'k6/http';
import { check } from 'k6';

export const options = {
    stages: [
        // Warm-up
        { duration: '30s', target: 100 },

        // Increase load gradually
        { duration: '30s', target: 250 },
        { duration: '30s', target: 500 },
        { duration: '30s', target: 750 },
        { duration: '30s', target: 1000 },
        { duration: '30s', target: 1500 },
        { duration: '30s', target: 2000 },
        { duration: '30s', target: 3000 },

        // Cool down
        { duration: '30s', target: 0 },
    ],

    thresholds: {
        // 95% of requests should finish within 1 second
        http_req_duration: ['p(95)<1000'],

        // Less than 1% request failures
        http_req_failed: ['rate<0.01'],
    },
};

export default function () {

    const payload = JSON.stringify({
        url: "https://leetcode.com/"
    });

    const params = {
        headers: {
            "Content-Type": "application/json",
        },
    };

    const res = http.post(
        "http://host.docker.internal:8080/api/v1/urls",
        payload,
        params
    );

    check(res, {
        "Status is 201": (r) => r.status === 201,
    });
}