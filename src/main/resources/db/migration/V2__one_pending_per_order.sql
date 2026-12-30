-- keep the oldest pending payment per order, fail the extras
UPDATE payments SET status = 'FAILED'
WHERE status = 'PENDING'
  AND id NOT IN (SELECT MIN(id) FROM payments
                 WHERE status = 'PENDING' GROUP BY order_id);

-- only one pending payment per order
CREATE UNIQUE INDEX one_pending_per_order
    ON payments (order_id)
    WHERE status = 'PENDING';