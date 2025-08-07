package org.apache.commons.net.smtp;

public final class SMTPReply {
    public static final int ACTION_ABORTED;
    public static final int ACTION_NOT_TAKEN;
    public static final int ACTION_OK;
    public static final int BAD_COMMAND_SEQUENCE;
    public static final int COMMAND_NOT_IMPLEMENTED;
    public static final int COMMAND_NOT_IMPLEMENTED_FOR_PARAMETER;
    public static final int HELP_MESSAGE;
    public static final int INSUFFICIENT_STORAGE;
    public static final int MAILBOX_NAME_NOT_ALLOWED;
    public static final int MAILBOX_UNAVAILABLE;
    public static final int SERVICE_CLOSING_TRANSMISSION_CHANNEL;
    public static final int SERVICE_NOT_AVAILABLE;
    public static final int SERVICE_READY;
    public static final int START_MAIL_INPUT;
    public static final int STORAGE_ALLOCATION_EXCEEDED;
    public static final int SYNTAX_ERROR_IN_ARGUMENTS;
    public static final int SYSTEM_STATUS;
    public static final int TRANSACTION_FAILED;
    public static final int UNRECOGNIZED_COMMAND;
    public static final int USER_NOT_LOCAL;
    public static final int USER_NOT_LOCAL_WILL_FORWARD;

    public static boolean isNegativePermanent(int v) {
    }

    public static boolean isNegativeTransient(int v) {
    }

    public static boolean isPositiveCompletion(int v) {
    }

    public static boolean isPositiveIntermediate(int v) {
    }

    public static boolean isPositivePreliminary(int v) {
    }
}

