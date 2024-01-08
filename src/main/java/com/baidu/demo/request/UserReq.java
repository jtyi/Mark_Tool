package com.baidu.demo.request;
import com.baidu.demo.entity.Type;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@TableName(value ="user")
@Data
public class UserReq implements Serializable{
        /**
         * 主键自增
         */
        @TableId(type = IdType.AUTO)
        private Long id;

        /**
         * 用户名
         */
        private String userName;

        /**
         * 手机号
         */
        private String phoneNo;

        /**
         * 密码
         */
        private String passWord;

        private List<Type> typeList;

        @TableField(exist = false)
        private static final long serialVersionUID = 1L;

        @Override
        public boolean equals(Object that) {
            if (this == that) {
                return true;
            }
            if (that == null) {
                return false;
            }
            if (getClass() != that.getClass()) {
                return false;
            }
            com.baidu.demo.entity.User other = (com.baidu.demo.entity.User) that;
            return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                    && (this.getUserName() == null ? other.getUserName() == null : this.getUserName().equals(other.getUserName()))
                    && (this.getPhoneNo() == null ? other.getPhoneNo() == null : this.getPhoneNo().equals(other.getPhoneNo()))
                    && (this.getPassWord() == null ? other.getPassWord() == null : this.getPassWord().equals(other.getPassWord()));
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
            result = prime * result + ((getUserName() == null) ? 0 : getUserName().hashCode());
            result = prime * result + ((getPhoneNo() == null) ? 0 : getPhoneNo().hashCode());
            result = prime * result + ((getPassWord() == null) ? 0 : getPassWord().hashCode());
            return result;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append(" [");
            sb.append("Hash = ").append(hashCode());
            sb.append(", id=").append(id);
            sb.append(", userName=").append(userName);
            sb.append(", phoneNo=").append(phoneNo);
            sb.append(", passWord=").append(passWord);
            sb.append(", serialVersionUID=").append(serialVersionUID);
            sb.append("]");
            return sb.toString();
        }
    }
