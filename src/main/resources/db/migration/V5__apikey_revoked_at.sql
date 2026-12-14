
ALTER TABLE apikey ADD COLUMN revoked_at TIMESTAMPTZ;


UPDATE apikey SET revoked_at = now() WHERE is_revoked;

ALTER TABLE apikey DROP COLUMN is_revoked;


ALTER TABLE apikey ADD CONSTRAINT uq_apikey_prefix UNIQUE (prefix);
