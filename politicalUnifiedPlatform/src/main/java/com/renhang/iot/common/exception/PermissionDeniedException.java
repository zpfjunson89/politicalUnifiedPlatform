package com.renhang.iot.common.exception;

/**
 * @author zhangpenghui
 * @date 18/4/16 15:12
 * @since v1.0.0
 */
public class PermissionDeniedException extends BaseException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public PermissionDeniedException( String messages) {
        super(10010, messages);
    }
	public PermissionDeniedException(Integer code, String messages) {
        super(code, messages);
    }
}
