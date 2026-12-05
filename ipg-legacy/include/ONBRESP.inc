 /*********************************************************************/
 /* INCLUDE  : ONBRESP  - ONBOARDING RESPONSE RECORD    ** DEMO DATA ** */
 /*********************************************************************/
 DCL 1 ONB_RESP,
       3 RSP_STATUS         CHAR(14),     /* APPROVED / PENDING_REVIEW*/
                                          /* / REJECTED               */
       3 RSP_REASON         CHAR(26),
       3 RSP_MERCHANT_ID    CHAR(10),
       3 RSP_RISK           CHAR(8),      /* STANDARD / HIGH          */
       3 RSP_PRICING_TIER   CHAR(5),      /* SMALL / MID / LARGE      */
       3 RSP_PCT_RATE       FIXED DEC(5,2),
       3 RSP_FIXED_FEE      FIXED DEC(5,2),
       3 RSP_DAILY_LIMIT    FIXED BIN(31),
       3 RSP_SETTLE_DAYS    FIXED BIN(15),
       3 RSP_BOARDING_REC   CHAR(62);
