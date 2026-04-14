package org.apache.commons.mail;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.Date;

import javax.mail.Session;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class EmailTest {

    private static final String[] TEST_EMAILS = {
        "ab@bc.com",
        "a.b@c.org",
        "abcdefghijklmnopqest@abcdefghijklmnopqrst.com.bd"
    };

    private EmailConcrete email;

    @Before
    public void setUpEmailTest() throws Exception {
        email = new EmailConcrete();
    }

    @After
    public void tearDownEmailTest() throws Exception {
        email = null;
    }

    // test that multiple bcc addresses are added 
    @Test
    public void testAddBcc() throws Exception {
        email.addBcc(TEST_EMAILS);
        assertEquals(3, email.getBccAddresses().size());
    }

    // test that one cc address is added 
    @Test
    public void testAddCc() throws Exception {
        email.addCc("cc@test.com");
        assertEquals(1, email.getCcAddresses().size());
    }

    // test that a header is stored correctly
    @Test
    public void testAddHeader() {
        email.addHeader("X-Test-Header", "HeaderValue");
        assertEquals("HeaderValue", email.getHeaders().get("X-Test-Header"));
    }

    // test that one reply-to address is added 
    @Test
    public void testAddReplyTo() throws Exception {
        email.addReplyTo("reply@test.com", "Reply User");
        assertEquals(1, email.getReplyToAddresses().size());

        InternetAddress replyAddress =
            (InternetAddress) email.getReplyToAddresses().get(0);
        assertEquals("reply@test.com", replyAddress.getAddress());
    }

    // test that host name is returned correctly
    @Test
    public void testGetHostName() {
        email.setHostName("smtp.test.com");
        assertEquals("smtp.test.com", email.getHostName());
    }

    // test that mail session is created successfully
    @Test
    public void testGetMailSession() throws Exception {
        email.setHostName("smtp.test.com");
        Session session = email.getMailSession();
        assertNotNull(session);
    }

    // test that sent date is not null
    @Test
    public void testGetSentDate() {
        Date sentDate = email.getSentDate();
        assertNotNull(sentDate);
    }

    // test that socket connection timeout is correct
    @Test
    public void testGetSocketConnectionTimeout() {
        email.setSocketConnectionTimeout(5000);
        assertEquals(5000, email.getSocketConnectionTimeout());
    }

    // test that from address is set the correct way
    @Test
    public void testSetFrom() throws Exception {
        email.setFrom("from@test.com");
        assertNotNull(email.getFromAddress());
        assertEquals("from@test.com", email.getFromAddress().getAddress());
    }

    // test that MIME message is built successfully
    @Test
    public void testBuildMimeMessage() throws Exception {
        email.setHostName("smtp.test.com");
        email.setFrom("from@test.com");
        email.addTo("to@test.com");
        email.setSubject("JUnit Test Subject");
        email.setMsg("JUnit Test Message");

        email.buildMimeMessage();

        MimeMessage mimeMessage = email.getMimeMessage();
        assertNotNull(mimeMessage);
    }
}