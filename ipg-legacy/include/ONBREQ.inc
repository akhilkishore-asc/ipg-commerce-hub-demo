 /*********************************************************************/
 /* INCLUDE  : ONBREQ   - ONBOARDING REQUEST RECORD     ** DEMO DATA ** */
 /* LRECL    : 102                                                    */
 /*********************************************************************/
 DCL 1 ONB_REQ,
       3 REQ_MERCHANT_ID    CHAR(10),     /* BLANK = ASSIGN NEXT ID   */
       3 REQ_LEGAL_NAME     CHAR(80),
       3 REQ_MCC            CHAR(4),      /* MAY ARRIVE AS 3 DIGITS   */
       3 REQ_COUNTRY        CHAR(2),      /* MAY ARRIVE LOWER CASE    */
       3 REQ_MONTHLY_VOL    PIC'(7)9V99', /* EXPECTED MONTHLY USD     */
       3 REQ_YEARS_IN_BUS   CHAR(3);      /* BLANK = NOT SUPPLIED     */
