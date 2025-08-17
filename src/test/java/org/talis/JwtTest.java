package org.talis;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwsHeader;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void GenerateJwtTest()
    {
        Map<String,Object> datamap = new HashMap<>();
        datamap.put("id",1);
        datamap.put("username","admin");
        String str= Jwts.builder().signWith(SignatureAlgorithm.HS256,"123456")
                        .addClaims(datamap)//Payload
                        .setExpiration(new Date(System.currentTimeMillis()+3600*1000))//过期时间
                                .compact();
        System.out.println(str);

    }

    @Test
    public void ParseJwtTest()
    {
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc1NTI2NjkwMH0.YTmLpQrIbcAQA3xO_YPqcjrERK_pjTiCA9UnQk1DjPU";
        Claims body = Jwts.parser().setSigningKey("123456").parseClaimsJws(token)//解析传入的令牌
                .getBody();//返回一个claim 本质是Map 可以解析自定义信息Payload
        //{id=1, username=admin, exp=1755266900}
        JwsHeader header = Jwts.parser().setSigningKey("123456").parseClaimsJws(token).getHeader();//{alg=HS256}
        System.out.println(header);
        System.out.println(body);
    }

}
