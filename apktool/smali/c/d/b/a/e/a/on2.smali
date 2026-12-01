.class public final synthetic Lc/d/b/a/e/a/on2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/rn2;

.field public final c:Lc/d/b/a/e/a/in2;

.field public final d:Lc/d/b/a/e/a/jn2;

.field public final e:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rn2;Lc/d/b/a/e/a/in2;Lc/d/b/a/e/a/jn2;Lc/d/b/a/e/a/dn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/on2;->b:Lc/d/b/a/e/a/rn2;

    iput-object p2, p0, Lc/d/b/a/e/a/on2;->c:Lc/d/b/a/e/a/in2;

    iput-object p3, p0, Lc/d/b/a/e/a/on2;->d:Lc/d/b/a/e/a/jn2;

    iput-object p4, p0, Lc/d/b/a/e/a/on2;->e:Lc/d/b/a/e/a/dn;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/on2;->b:Lc/d/b/a/e/a/rn2;

    iget-object v1, p0, Lc/d/b/a/e/a/on2;->c:Lc/d/b/a/e/a/in2;

    iget-object v2, p0, Lc/d/b/a/e/a/on2;->d:Lc/d/b/a/e/a/jn2;

    iget-object v3, p0, Lc/d/b/a/e/a/on2;->e:Lc/d/b/a/e/a/dn;

    .line 1
    :try_start_0
    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->f()Landroid/os/IInterface;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/ln2;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/in2;->p()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/ln2;->T1(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/ln2;->P1(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object v1

    :goto_0
    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->zza()Z

    move-result v2

    if-nez v2, :cond_1

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "No entry contents."

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    iget-object v1, v0, Lc/d/b/a/e/a/rn2;->c:Lc/d/b/a/e/a/un2;

    invoke-static {v1}, Lc/d/b/a/e/a/un2;->a(Lc/d/b/a/e/a/un2;)V

    return-void

    :cond_1
    new-instance v5, Lc/d/b/a/e/a/qn2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->t()Ljava/io/InputStream;

    move-result-object v2

    invoke-direct {v5, v0, v2}, Lc/d/b/a/e/a/qn2;-><init>(Lc/d/b/a/e/a/rn2;Ljava/io/InputStream;)V

    invoke-virtual {v5}, Ljava/io/PushbackInputStream;->read()I

    move-result v2

    const/4 v4, -0x1

    if-eq v2, v4, :cond_2

    invoke-virtual {v5, v2}, Ljava/io/PushbackInputStream;->unread(I)V

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->u()Z

    move-result v6

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->x()Z

    move-result v7

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->w()J

    move-result-wide v8

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn2;->v()Z

    move-result v10

    .line 3
    new-instance v1, Lc/d/b/a/e/a/wn2;

    move-object v4, v1

    invoke-direct/range {v4 .. v10}, Lc/d/b/a/e/a/wn2;-><init>(Ljava/io/InputStream;ZZJZ)V

    .line 4
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    return-void

    :cond_2
    new-instance v1, Ljava/io/IOException;

    const-string v2, "Unable to read from cache."

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v1

    goto :goto_1

    :catch_1
    move-exception v1

    :goto_1
    const-string v2, "Unable to obtain a cache service instance."

    invoke-static {v2, v1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    iget-object v0, v0, Lc/d/b/a/e/a/rn2;->c:Lc/d/b/a/e/a/un2;

    invoke-static {v0}, Lc/d/b/a/e/a/un2;->a(Lc/d/b/a/e/a/un2;)V

    return-void
.end method
