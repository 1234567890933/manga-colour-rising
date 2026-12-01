.class public final synthetic Lc/d/b/a/e/a/uz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/xz0;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/wf1;

.field public final e:Lc/d/b/a/e/a/kv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xz0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uz0;->b:Lc/d/b/a/e/a/xz0;

    iput-object p2, p0, Lc/d/b/a/e/a/uz0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/uz0;->d:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/uz0;->e:Lc/d/b/a/e/a/kv0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/uz0;->b:Lc/d/b/a/e/a/xz0;

    iget-object v1, p0, Lc/d/b/a/e/a/uz0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v2, p0, Lc/d/b/a/e/a/uz0;->d:Lc/d/b/a/e/a/wf1;

    iget-object v3, p0, Lc/d/b/a/e/a/uz0;->e:Lc/d/b/a/e/a/kv0;

    iget-object v0, v0, Lc/d/b/a/e/a/xz0;->d:Lc/d/b/a/e/a/zz0;

    .line 1
    invoke-static {v1, v2, v3}, Lc/d/b/a/e/a/zz0;->c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V

    return-void
.end method
