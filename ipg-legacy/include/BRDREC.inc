 /*********************************************************************/
 /* INCLUDE  : BRDREC   - BOARDING RECORD (62 BYTES)    ** DEMO DATA ** */
 /* READ BY  : BILLING EXPORT, SETTLEMENT SCHEDULER, PARTNER FEEDS    */
 /*            DO NOT MOVE FIELDS - CONSUMERS PARSE BY POSITION       */
 /*********************************************************************/
 DCL 1 BRD_REC,
       3 BRD_MERCHANT_ID    CHAR(10),
       3 BRD_LEGAL_NAME     CHAR(30),     /* UPPER CASE, TRUNCATED    */
       3 BRD_MCC            CHAR(4),
       3 BRD_COUNTRY        CHAR(2),
       3 BRD_RISK           CHAR(1),      /* S = STANDARD, H = HIGH   */
       3 BRD_PCT_RATE       PIC'99999',   /* RATE X 100  2.90->00290  */
       3 BRD_FIXED_FEE      PIC'9999',    /* CENTS                    */
       3 BRD_DAILY_LIM_K    PIC'999999';  /* DOLLARS / 100            */
