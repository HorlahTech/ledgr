-- API-key login needs to find a key before the tenant is known, but RLS hides
-- every apikey row until app.tenant_id is set. This function does that one
-- lookup with its owner's rights (SECURITY DEFINER), so it can see past RLS.
--
-- Safe because:
--   * it only returns the row for one exact prefix (no listing, no writing);
--   * only ledgr_app may call it (see REVOKE/GRANT below);
--   * the caller still has to match the hash with the full secret.
--
-- Note: the owner (the user Flyway runs as) must be a superuser or have
-- BYPASSRLS, because FORCE ROW LEVEL SECURITY applies to table owners too.
CREATE FUNCTION find_api_key(p_prefix TEXT)
RETURNS TABLE (tenant_id UUID, hash VARCHAR, revoked_at TIMESTAMPTZ)
LANGUAGE sql
STABLE
SECURITY DEFINER
SET search_path = public
AS $$
    SELECT k.tenant_id, k.hash, k.revoked_at
    FROM apikey k
    WHERE k.prefix = p_prefix
$$;

-- New functions can be called by everyone (PUBLIC) by default. Lock it down.
REVOKE ALL ON FUNCTION find_api_key(TEXT) FROM PUBLIC;
GRANT EXECUTE ON FUNCTION find_api_key(TEXT) TO ledgr_app;
