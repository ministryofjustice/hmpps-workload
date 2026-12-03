ALTER TABLE reductions_reports ALTER COLUMN reduction_type DROP NOT NULL;
ALTER TABLE reductions_reports ALTER COLUMN reduction_hours DROP NOT NULL;
ALTER TABLE reductions_reports ALTER COLUMN reduction_status DROP NOT NULL;
ALTER TABLE reductions_reports ALTER COLUMN start_date DROP NOT NULL;
ALTER TABLE reductions_reports ALTER COLUMN expiry_date DROP NOT NULL;
