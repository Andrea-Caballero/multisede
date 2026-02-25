import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  scenarios: {
    read_peak: {
      executor: 'constant-arrival-rate',
      rate: 3000,          // 3000 TPS
      timeUnit: '1s',
      duration: '2m',
      preAllocatedVUs: 200,
      maxVUs: 400,
    },
  },
  thresholds: {
    http_req_duration: ['p(95)<120'],   // SLA
    http_req_failed: ['rate<0.001'],    // < 0.1%
  },
};

const BASE_URL = 'http://127.0.0.1:8080';

export default function () {
  const store = 'BOGOTA';
  const sku = 'SKU123';

  const res = http.get(`${BASE_URL}/inventory/${store}/${sku}`);

  check(res, {
    'status is 200': (r) => r.status === 200,
  });

  sleep(0.001);
}

