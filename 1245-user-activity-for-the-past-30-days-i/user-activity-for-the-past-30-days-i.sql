# Write your MySQL query statement below
SELECT activity_date as day, COUNT(DISTINCT(user_id)) as active_users
FROM Activity
WHERE activity_date >= DATE_SUB('2019-07-27', INTERVAL 29 DAY)
AND activity_date < DATE_ADD('2019-07-27', INTERVAL 1 DAY)
GROUP BY activity_date
