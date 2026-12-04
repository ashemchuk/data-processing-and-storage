(ns task-c1)

(defn append_letter [prefix letters]
  (map (fn [letter] (str prefix letter)) letters)
)

(defn remove_letters [prefix letters]
  (remove (fn [letter] (= (str (last prefix)) letter)) letters)
)

(defn next_iter [prefixs letters]
  (reduce (fn [acc p] (concat acc (append_letter p (remove_letters p letters))))
          '()
          prefixs
  )
)

(defn generate_strings [alph n]
  ( if (<= n 0)
    '()
    (reduce (fn [prefixs _] (next_iter prefixs alph))
            alph
            (range 1 n)
    )
  )
)
(println "Test 1 (alphabet ('a' 'b' 'c'), N=2):" (generate_strings '("a" "b" "c") 2))
(println "Test 2 (alphabet ('a' 'b' 'c'), N=3):" (generate_strings '("a" "b" "c") 3))
(println "Test 3 (alphabet ('a' 'b'), N=1):" (generate_strings '("a" "b") 1))
(println "Test 4 (alphabet ('a' 'b'), N=0):" (generate_strings '("a" "b") 0))

;Test 1 (alphabet ('a' 'b' 'c'), N=2): (ab ac ba bc ca cb)
;Test 2 (alphabet ('a' 'b' 'c'), N=3): (aba abc aca acb bab bac bca bcb cab cac cba cbc)
;Test 3 (alphabet ('a' 'b'), N=1): (a b)
;Test 4 (alphabet ('a' 'b'), N=0): ()