USE acad_db;

CREATE TABLE fee_payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_mode VARCHAR(30) NOT NULL,

    FOREIGN KEY (student_id)
    REFERENCES students(student_id)
);

INSERT INTO fee_payments
(student_id, amount, payment_date, payment_mode)
VALUES
(1, 5000, '2026-12-01', 'Cash'),
(1, 3000, '2026-12-05', 'UPI'),
(2, 6000, '2026-12-02', 'Online'),
(2, 2000, '2026-12-06', 'UPI'),
(3, 7000, '2026-12-03', 'Cash'),
(3, 3000, '2026-12-07', 'Online'),
(4, 8000, '2026-12-04', 'UPI'),
(5, 4000, '2026-12-08', 'Cash'),
(5, 3000, '2026-12-09', 'Online'),
(6, 5000, '2026-12-10', 'UPI');

SELECT
    s.full_name,
    c.fees AS course_fee,
    COALESCE(SUM(fp.amount), 0) AS total_paid,
    c.fees - COALESCE(SUM(fp.amount), 0) AS remaining_balance

FROM students s

JOIN courses c
ON s.course_id = c.course_id

LEFT JOIN fee_payments fp
ON s.student_id = fp.student_id

GROUP BY s.student_id, s.full_name, c.fees

ORDER BY s.full_name;


SELECT
    payment_mode,
    COUNT(payment_id) AS total_transactions,
    SUM(amount) AS total_collection

FROM fee_payments

GROUP BY payment_mode

ORDER BY total_collection DESC;
