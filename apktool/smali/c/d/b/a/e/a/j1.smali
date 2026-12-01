.class public final Lc/d/b/a/e/a/j1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/uc;

.field public final b:Lc/d/b/a/e/a/gs2;

.field public final c:Lc/d/b/a/a/q;

.field public final d:Lc/d/b/a/e/a/i1;

.field public e:Lc/d/b/a/e/a/tr2;

.field public f:Lc/d/b/a/a/c;

.field public g:[Lc/d/b/a/a/f;

.field public h:Lc/d/b/a/a/s/c;

.field public i:Lc/d/b/a/e/a/t;

.field public j:Lc/d/b/a/a/r;

.field public k:Ljava/lang/String;

.field public final l:Landroid/view/ViewGroup;

.field public m:I

.field public n:Z

.field public o:Lc/d/b/a/a/n;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/uc;

    invoke-direct {v1}, Lc/d/b/a/e/a/uc;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/j1;->a:Lc/d/b/a/e/a/uc;

    new-instance v1, Lc/d/b/a/a/q;

    invoke-direct {v1}, Lc/d/b/a/a/q;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/j1;->c:Lc/d/b/a/a/q;

    new-instance v1, Lc/d/b/a/e/a/i1;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/i1;-><init>(Lc/d/b/a/e/a/j1;)V

    iput-object v1, p0, Lc/d/b/a/e/a/j1;->d:Lc/d/b/a/e/a/i1;

    iput-object p1, p0, Lc/d/b/a/e/a/j1;->l:Landroid/view/ViewGroup;

    iput-object v0, p0, Lc/d/b/a/e/a/j1;->b:Lc/d/b/a/e/a/gs2;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput p2, p0, Lc/d/b/a/e/a/j1;->m:I

    return-void
.end method

.method public static a(Landroid/content/Context;[Lc/d/b/a/a/f;I)Lc/d/b/a/e/a/hs2;
    .locals 5

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p1, v2

    sget-object v4, Lc/d/b/a/a/f;->p:Lc/d/b/a/a/f;

    invoke-virtual {v3, v4}, Lc/d/b/a/a/f;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/hs2;->u()Lc/d/b/a/e/a/hs2;

    move-result-object p0

    return-object p0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/hs2;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/hs2;-><init>(Landroid/content/Context;[Lc/d/b/a/a/f;)V

    const/4 p0, 0x1

    if-ne p2, p0, :cond_2

    move v1, p0

    :cond_2
    iput-boolean v1, v0, Lc/d/b/a/e/a/hs2;->k:Z

    return-object v0
.end method


# virtual methods
.method public final b()Lc/d/b/a/a/f;
    .locals 4

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/t;->p()Lc/d/b/a/e/a/hs2;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v1, v0, Lc/d/b/a/e/a/hs2;->f:I

    iget v2, v0, Lc/d/b/a/e/a/hs2;->c:I

    iget-object v0, v0, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    .line 1
    new-instance v3, Lc/d/b/a/a/f;

    invoke-direct {v3, v1, v2, v0}, Lc/d/b/a/a/f;-><init>(IILjava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    .line 2
    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/j1;->g:[Lc/d/b/a/a/f;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    aget-object v0, v0, v1

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/j1;->k:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-interface {v0}, Lc/d/b/a/e/a/t;->q()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/j1;->k:Ljava/lang/String;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/j1;->k:Ljava/lang/String;

    return-object v0
.end method

.method public final d(Lc/d/b/a/e/a/tr2;)V
    .locals 2

    :try_start_0
    iput-object p1, p0, Lc/d/b/a/e/a/j1;->e:Lc/d/b/a/e/a/tr2;

    iget-object v0, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/ur2;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/ur2;-><init>(Lc/d/b/a/e/a/tr2;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/t;->r2(Lc/d/b/a/e/a/d;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final varargs e([Lc/d/b/a/a/f;)V
    .locals 3

    iput-object p1, p0, Lc/d/b/a/e/a/j1;->g:[Lc/d/b/a/a/f;

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/j1;->l:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/j1;->g:[Lc/d/b/a/a/f;

    iget v2, p0, Lc/d/b/a/e/a/j1;->m:I

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/j1;->a(Landroid/content/Context;[Lc/d/b/a/a/f;I)Lc/d/b/a/e/a/hs2;

    move-result-object v0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/t;->E2(Lc/d/b/a/e/a/hs2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/j1;->l:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->requestLayout()V

    return-void
.end method

.method public final f(Lc/d/b/a/a/s/c;)V
    .locals 2

    :try_start_0
    iput-object p1, p0, Lc/d/b/a/e/a/j1;->h:Lc/d/b/a/a/s/c;

    iget-object v0, p0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/ul2;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/ul2;-><init>(Lc/d/b/a/a/s/c;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/t;->s3(Lc/d/b/a/e/a/y;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
