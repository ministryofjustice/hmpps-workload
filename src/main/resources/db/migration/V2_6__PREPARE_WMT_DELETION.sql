ALTER SCHEMA app RENAME TO app_to_delete;
ALTER SCHEMA dbo RENAME TO dbo_to_delete;
ALTER SCHEMA staging RENAME TO staging_to_delete;

CREATE SCHEMA public_to_delete;
ALTER TABLE public.WORKLOAD_CALCULATION SET SCHEMA public_to_delete;