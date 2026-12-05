 /*********************************************************************/
 /* INCLUDE  : MERCHMST - MERCHANT MASTER RECORD        ** DEMO DATA ** */
 /* FILE     : IPG.MERCHANT.MASTER   LRECL 100                        */
 /*********************************************************************/
 DCL 1 MST_REC,
       3 MST_MERCHANT_ID    CHAR(10),
       3 MST_LEGAL_NAME     CHAR(80),
       3 MST_MCC            CHAR(4),
       3 MST_COUNTRY        CHAR(2),
       3 MST_STATUS         CHAR(4);      /* ACTV / SUSP / CLSD       */
