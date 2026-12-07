# Write your MySQL query statement below
select v.customer_id,count(visit_id) as count_no_trans
from visits v
left join transactions t using (visit_id)
group by customer_id,transaction_id
having transaction_id is null;