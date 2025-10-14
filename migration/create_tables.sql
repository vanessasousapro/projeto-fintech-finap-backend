CREATE SEQUENCE SQ_USER
    START WITH 1
    INCREMENT BY 1 NOCACHE
NOCYCLE;

CREATE SEQUENCE SQ_GOAL
    START WITH 1
    INCREMENT BY 1 NOCACHE
NOCYCLE;

CREATE SEQUENCE SQ_TRANSACTION
    START WITH 1
    INCREMENT BY 1 NOCACHE
NOCYCLE;

-- T_USER
CREATE TABLE T_USER
(
    user_id    NUMBER PRIMARY KEY,
    name       VARCHAR2(100) NOT NULL,
    email      VARCHAR2(150) NOT NULL,
    password   VARCHAR2(200) NOT NULL,
    created_at DATE DEFAULT SYSDATE NOT NULL
);

-- T_GOAL_FINANCIAL
CREATE TABLE T_GOAL_FINANCIAL
(
    goal_id      NUMBER PRIMARY KEY,
    user_id      NUMBER               NOT NULL,
    goal_name    VARCHAR2(100) NOT NULL,
    value_target NUMBER(14,2) NOT NULL,
    date_goal    DATE                 NOT NULL,
    created_at   DATE DEFAULT SYSDATE NOT NULL,
    CONSTRAINT fk_goal_user
        FOREIGN KEY (user_id) REFERENCES T_USER (user_id)
);

-- T_TRANSACTION
CREATE TABLE T_TRANSACTION
(
    transaction_id NUMBER PRIMARY KEY,
    user_id        NUMBER               NOT NULL,
    goal_id        NUMBER NULL,
    value          NUMBER(14,2) NOT NULL,
    type           VARCHAR2(20) NOT NULL, -- enum
    bank           VARCHAR2(30) NOT NULL, -- enum
    created_at     DATE DEFAULT SYSDATE NOT NULL,
    CONSTRAINT fk_tx_user
        FOREIGN KEY (user_id) REFERENCES T_USER (user_id),
    CONSTRAINT fk_tx_goal
        FOREIGN KEY (goal_id) REFERENCES T_GOAL_FINANCIAL (goal_id),
    CONSTRAINT chk_tx_type
        CHECK (UPPER(type) IN ('INCOME', 'EXPENSE')),
    CONSTRAINT chk_tx_bank
        CHECK (UPPER(bank) IN ('ITAU', 'SANTANDER', 'BRADESCO', 'NUBANK', 'INTER'))
);

-- Índices úteis
CREATE INDEX ix_tx_user ON T_TRANSACTION (user_id);
CREATE INDEX ix_tx_goal ON T_TRANSACTION (goal_id);
CREATE INDEX ix_tx_user_type_d ON T_TRANSACTION (user_id, type, created_at
                                                 DESC);