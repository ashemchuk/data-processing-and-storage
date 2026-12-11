(ns benchmark
  (:require [task-c3 :as c3]))

(defn heavy-even? [x]
  (Thread/sleep 10)
  (even? x))

(defn benchmark []
  (let [input (range 128)]
    (println "filter")
    (time (doall (filter heavy-even? input)))

    (println "p-filter")
    (time (doall (c3/p-filter heavy-even? input)))))

(try
  (benchmark)
  (finally
    (shutdown-agents)))