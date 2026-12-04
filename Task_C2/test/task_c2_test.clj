(ns task-c2-test
  (:require [clojure.test :as test]
            [task-c2 :as sut]))

(test/deftest sieve-step-test
  (test/is (= '(3 5 7 9)
              (sut/sieve_step '(2 3 4 5 6 7 8 9))))
  (test/is (= '(5 7 11 13)
              (sut/sieve_step '(3 5 7 9 11 13 15)))))

(test/deftest first-ten-primes-test
  (test/is (= '(2 3 5 7 11 13 17 19 23 29)
              (take 10 (sut/primes)))))

(test/deftest hundredth-prime-test
  (test/is (= 541 (nth (sut/primes) 99))))
