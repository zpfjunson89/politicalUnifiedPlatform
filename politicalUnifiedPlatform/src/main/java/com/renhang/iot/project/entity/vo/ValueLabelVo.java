package com.renhang.iot.project.entity.vo;
import java.util.List;

/**
 * key-value Vo
 */
public class ValueLabelVo  {

    
	public ValueLabelVo() {
		super();
	}

	public ValueLabelVo(String label, String value,String pvalue) {
		super();
		this.label = label;
		this.value = value;
		this.pvalue = pvalue;
	}

	private String label;
    private String value;
    private String pvalue;
    private List<ValueLabelVo> children;
    
	public String getLabel() {
		return label;
	}
	public void setLabel(String label) {
		this.label = label;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}

	public String getPvalue() {
		return pvalue;
	}

	public void setPvalue(String pvalue) {
		this.pvalue = pvalue;
	}

	public List<ValueLabelVo> getChildren() {
		return children;
	}

	public void setChildren(List<ValueLabelVo> children) {
		this.children = children;
	}
	
 
}
