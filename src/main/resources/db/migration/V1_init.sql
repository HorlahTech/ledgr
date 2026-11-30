CREATE TABLE tennants (
    id            UUID  PRIMARY KEY DEFAULT gen_random_uuid(),
    email         VARCHAR(255) NOT NULL,
    business_name VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT ck_users_email_lowercase CHECK (email = lower(email)),
);
CREATE UNIQUE INDEX ux_users_email ON users (email);

CREATE TABLE payments(
    id       UUID  PRIMARY KEY DEFAULT gen_random_uuid(), 
    amount        BIGINT NOT NULL,
    refrence      VARCHAR(255)
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
);
CREATE TABLE notifications(
    id      UUID  PRIMARY KEY DEFAULT gen_random_uuid(), 
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
);
CREATE TABLE ledger(
    id       UUID  PRIMARY KEY DEFAULT gen_random_uuid(), 
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
);
CREATE TABLE invoicing(
    id       UUID  PRIMARY KEY DEFAULT gen_random_uuid(), 
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
);