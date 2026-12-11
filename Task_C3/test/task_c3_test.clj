(ns task-c3-test
  (:require [clojure.test :as test]
            [task-c3 :as sut]))

(test/deftest infinite-input-test
  (test/testing "Returns the first ten matches from an infinite input"
    (test/is (= (take 10 (filter even? (iterate inc 1)))
                (take 10 (sut/p-filter even? (iterate inc 1)))))))

(test/deftest lazy-result-test
  (test/testing "Returns a lazy sequence"
    (test/is (instance? clojure.lang.LazySeq
                        (sut/p-filter even? (iterate inc 1))))))

(test/deftest finite-input-test
  (test/testing "Returns an empty result for empty input"
    (test/is (empty? (sut/p-filter even? [] 4 2))))

  (test/testing "Continues after a block with no matches"
    (test/is (= '(2)
                (sut/p-filter even? [1 3 5 7 2] 4 2))))

  (test/testing "Preserves order and duplicates across a partial final block"
    (test/is (= '(8 2 8 4)
                (sut/p-filter even? [8 1 2 8 4] 4 2)))))
