(ns task-c3)

(defn process-block [pred block sub-block-size]
  (let [sub-blocks (partition-all sub-block-size block)]
    (->>  sub-blocks
          (map (fn [coll] (future (doall (filter pred coll)))))
          (doall)
          (map deref)
          (reduce concat)
    )
  )
)

(defn p-filter
  ([pred coll]
   (p-filter pred coll 32 4)
  )
  ([pred coll block-size threads-per-block]
   (let [blocks (partition-all block-size coll),
         subblock-size (int (Math/ceil (/ block-size threads-per-block)))]
       (mapcat #(process-block pred % subblock-size) blocks) ;~(apply concat (map f colls))
   )
  )
)
