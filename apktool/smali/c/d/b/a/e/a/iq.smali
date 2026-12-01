.class public final Lc/d/b/a/e/a/iq;
.super Lc/d/b/a/a/v/b/z;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/so;

.field public final c:Lc/d/b/a/e/a/qq;

.field public final d:Ljava/lang/String;

.field public final e:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/so;Lc/d/b/a/e/a/qq;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/v/b/z;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/iq;->b:Lc/d/b/a/e/a/so;

    iput-object p2, p0, Lc/d/b/a/e/a/iq;->c:Lc/d/b/a/e/a/qq;

    iput-object p3, p0, Lc/d/b/a/e/a/iq;->d:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/iq;->e:[Ljava/lang/String;

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->z:Lc/d/b/a/e/a/jq;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/jq;->b:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/iq;->c:Lc/d/b/a/e/a/qq;

    iget-object v1, p0, Lc/d/b/a/e/a/iq;->d:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/iq;->e:[Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/qq;->j(Ljava/lang/String;[Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v1, Lc/d/b/a/e/a/gq;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/gq;-><init>(Lc/d/b/a/e/a/iq;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v0

    sget-object v1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v2, Lc/d/b/a/e/a/gq;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/gq;-><init>(Lc/d/b/a/e/a/iq;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    throw v0
.end method
