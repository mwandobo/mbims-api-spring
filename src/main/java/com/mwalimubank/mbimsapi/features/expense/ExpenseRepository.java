package com.mwalimubank.mbimsapi.features.expense;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Long> , JpaSpecificationExecutor<ExpenseEntity>{

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = """
    MERGE INTO MBIMS.expense AS t
    USING (
        SELECT
            s.FK_UNITCODETRXUNIT   AS unit_id,
            s.FK_USRCODE           AS user_code,
            s.LINE_NUM             AS line_num,
            c.id                   AS customer_id,
            s.TRN_DATE             AS trx_date,
            s.TRN_SNUM             AS trx_snum,
            s.TRX_SN               AS trx_sn,
            s.TRX_CODE             AS trx_code,
            s.ID_PRODUCT           AS product_id,
            s.ACCOUNT_NUMBER       AS account_number,
            s.DC_AMOUNT            AS dc_amount,
            s.FC_AMOUNT            AS fc_amount,
            s.AVAILABILITY_DATE    AS availability_date,
            s.TMSTAMP              AS tmstamp,
            s.CURRENCY_SHORT_DES   AS currency,
            s.TRX_USR              AS trx_user_code,
            COALESCE(s.EXTERNAL_GLACCOUNT, s.FK_GLG_ACCOUNTACCO) AS gl_account_code,
            s.JUSTIFIC_DESCR       AS justification,
            s.SUBSYSTEM            AS subsystem
        FROM PROFITS.GLI_TRX_EXTRACT s
        LEFT JOIN MBIMS.customer c
            ON CAST(c.cust_id AS VARCHAR(20)) = CAST(s.CUST_ID AS VARCHAR(20))
      WHERE (
                s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.01.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.02.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.03.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.05.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.06.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0005%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0009%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0011%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.0.09.0015%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0008%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0009%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0010%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0011%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0012%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.01.0013%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.02.0005%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.1.02.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.01.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.03.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.03.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.03.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.04.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.04.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.2.04.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.02.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.02.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.02.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.02.0008%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.02.0011%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.3.03.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.01.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.02.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.02.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.02.0007%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.02.0013%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.03.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.4.03.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.01.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.01.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.01.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.02.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.04.0005%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.04.0009%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.04.0011%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.05.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.07.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.08.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.09.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.10.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0005%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.11.0007%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.12.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.12.0006%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.16.0002%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.16.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.17.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.17.0004%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.19.0001%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.0.5.22.0003%'
             OR s.FK_GLG_ACCOUNTACCO LIKE '7.4.0.00.0001%'
         )
    ) AS s
    ON (
        t.unit_id     = s.unit_id
        AND t.user_code = s.user_code
        AND t.line_num  = s.line_num
        AND t.trx_date  = s.trx_date
        AND t.trx_snum  = s.trx_snum
    )
    WHEN MATCHED THEN
        UPDATE SET
            customer_id       = s.customer_id,
            trx_sn            = s.trx_sn,
            trx_code          = s.trx_code,
            product_id        = s.product_id,
            account_number    = s.account_number,
            dc_amount         = s.dc_amount,
            fc_amount         = s.fc_amount,
            availability_date = s.availability_date,
            tmstamp           = s.tmstamp,
            currency          = s.currency,
            trx_user_code     = s.trx_user_code,
            gl_account_code   = s.gl_account_code,
            justification     = s.justification,
            sub_system        = s.subsystem,
            updated_at        = CURRENT_TIMESTAMP,
                deleted    = 0
    WHEN NOT MATCHED THEN
        INSERT (
            unit_id, user_code, line_num, customer_id, trx_date, trx_snum,
            trx_sn, trx_code, product_id, account_number, dc_amount, fc_amount,
            availability_date, tmstamp, currency, trx_user_code,
            gl_account_code, justification, sub_system, created_at, updated_at,deleted
        ) VALUES (
            s.unit_id, s.user_code, s.line_num, s.customer_id, s.trx_date, s.trx_snum,
            s.trx_sn, s.trx_code, s.product_id, s.account_number, s.dc_amount, s.fc_amount,
            s.availability_date, s.tmstamp, s.currency, s.trx_user_code,
            s.gl_account_code, s.justification, s.subsystem,
            CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0
        )
    """, nativeQuery = true)
    int upsertExpenseTransactions();
}







