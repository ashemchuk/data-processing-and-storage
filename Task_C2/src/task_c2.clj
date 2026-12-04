(ns task-c2)

(defn sieve_step [candidates]
  (let [p (first candidates)]
    (for [x (rest candidates)
          :when (not= 0 (mod x p))]
          x
    )
  )
)

(defn primes []
  (let [numbers (iterate inc 2)
        states  (iterate sieve_step numbers)]
    (for [candidates states]
      (first candidates))
  )
)
