package hudson.plugins.git.extensions.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.cloudbees.plugins.credentials.common.StandardCredentials;
import hudson.model.Run;
import hudson.plugins.git.GitException;
import hudson.plugins.git.GitSCM;
import hudson.util.LogTaskListener;
import org.eclipse.jgit.transport.RefSpec;
import org.jenkinsci.plugins.gitclient.CheckoutCommand;
import org.jenkinsci.plugins.gitclient.CloneCommand;
import org.jenkinsci.plugins.gitclient.GitClient;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

class PartialCloneFilterTest {

    private static final String BLOBLESS_FILTER_SPEC = "blob:none";

    private PartialCloneFilter bloblessPartialCloneFilter;
    // private SparseCheckoutPaths emptySparseCheckoutPaths;
    // private List<SparseCheckoutPath> emptySparseCheckoutPathList;

    // private SparseCheckoutPaths sparseCheckoutPaths;
    // private List<SparseCheckoutPath> sparseCheckoutPathList;

    // private static final String SRC_DIR_NAME = "src";
    // private static final SparseCheckoutPath SRC_SPARSE_CHECKOUT_PATH = new
    // SparseCheckoutPath(SRC_DIR_NAME);

    // private LogTaskListener listener;
    // private LogHandler handler;
    // private int logCount = 0;

    @BeforeEach
    void beforeEach() {
        bloblessPartialCloneFilter = new PartialCloneFilter(BLOBLESS_FILTER_SPEC);
    }

    @Test
    void testGetFilterSpec() {
        assertThat(bloblessPartialCloneFilter.getFilterSpec(), is(BLOBLESS_FILTER_SPEC));
    }

    @Test
    void testDecorateCloneCommand() throws Exception {
        // GitSCM scm = null;
        // Run build = null;
        // GitClient git = null;
        // CloneCommand cmd = null;
        // sparseCheckoutPaths.decorateCloneCommand(scm, build, git, listener, cmd);
        // assertThat(handler.getMessages(), hasItem("Using no checkout clone with sparse checkout."));
    }

    @Test
    void testDecorateCloneCommandEmpty() throws Exception {
        // GitSCM scm = null;
        // Run build = null;
        // GitClient git = null;
        // CloneCommand cmd = null;
        // emptySparseCheckoutPaths.decorateCloneCommand(scm, build, git, listener, cmd);
        // assertThat(handler.getMessages(), is(empty()));
    }

    @Test
    void testDecorateCheckoutCommand() throws Exception {
        // GitSCM scm = null;
        // Run build = null;
        // GitClient git = null;
        // MyCheckoutCommand cmd = new MyCheckoutCommand();
        // sparseCheckoutPaths.decorateCheckoutCommand(scm, build, git, listener, cmd);
        // assertThat(cmd.getSparsePathNames(), hasItems(SRC_DIR_NAME));
    }

    @Test
    void equalsContract() {
        EqualsVerifier.forClass(PartialCloneFilter.class).usingGetClass().verify();
    }

    @Test
    void testHashCode() {
        PartialCloneFilter bloblessPartialCloneFilterCopy = new PartialCloneFilter(BLOBLESS_FILTER_SPEC);
        assertThat(bloblessPartialCloneFilter.hashCode(), is(bloblessPartialCloneFilterCopy.hashCode()));
        assertThat(bloblessPartialCloneFilter, is(bloblessPartialCloneFilterCopy));
    }

    @Test
    void testToString() {
        assertThat(bloblessPartialCloneFilter.toString(), is("PartialCloneFilter{filterSpec=blob:none}"));
    }

    private static class MyCloneCommand implements CloneCommand {

        private String filterSpec;

        String getFilterSpec() {
            return filterSpec;
        }

        @Override
        public CloneCommand url(String url) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand repositoryName(String name) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand shallow() {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand shallow(boolean shallow) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand shared() {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand shared(boolean shared) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand reference(String reference) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand timeout(Integer timeout) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand noCheckout() {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand tags(boolean tags) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand refspecs(List<RefSpec> refspecs) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand depth(Integer depth) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override
        public CloneCommand filter(String filterSpec) {
            this.filterSpec = filterSpec;
            return this;
        }


        @Override
        public void execute() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
