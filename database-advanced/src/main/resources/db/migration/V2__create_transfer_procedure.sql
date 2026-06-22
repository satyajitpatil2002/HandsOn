CREATE OR REPLACE PROCEDURE transfer_money(
    p_sender   VARCHAR,
    p_receiver VARCHAR,
    p_amount   NUMERIC
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_balance NUMERIC;
BEGIN
    -- Senderbalance check karo
    SELECT balance INTO v_balance
    FROM accounts
    WHERE account_no = p_sender;

    -- Insufficient balance check
    IF v_balance < p_amount THEN
        RAISE EXCEPTION 'Insufficient balance. Available: %, Required: %',
            v_balance, p_amount;
    END IF;

    -- Transfer 
    UPDATE accounts
    SET balance = balance - p_amount
    WHERE account_no = p_sender;

    UPDATE accounts
    SET balance = balance + p_amount
    WHERE account_no = p_receiver;

END;
$$;