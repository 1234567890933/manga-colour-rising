.class public Lc/d/b/a/e/a/au1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/zt1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<PrimitiveT:",
        "Ljava/lang/Object;",
        "KeyProtoT::",
        "Lc/d/b/a/e/a/b62;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/zt1<",
        "TPrimitiveT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/du1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/du1<",
            "TKeyProtoT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TPrimitiveT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/du1;Ljava/lang/Class;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/du1<",
            "TKeyProtoT;>;",
            "Ljava/lang/Class<",
            "TPrimitiveT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/du1;->f()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-class v0, Ljava/lang/Void;

    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    aput-object p1, v1, v2

    const/4 p1, 0x1

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    aput-object p2, v1, p1

    const-string p1, "Given internalKeyMananger %s does not support primitive class %s"

    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iput-object p1, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    iput-object p2, p0, Lc/d/b/a/e/a/au1;->b:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/du1;->g()Lc/d/b/a/e/a/bu1;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->a(Lc/d/b/a/e/a/b62;)V

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Lc/d/b/a/e/a/j52; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Ljava/security/GeneralSecurityException;

    iget-object v1, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/du1;->g()Lc/d/b/a/e/a/bu1;

    move-result-object v1

    .line 4
    iget-object v1, v1, Lc/d/b/a/e/a/bu1;->a:Ljava/lang/Class;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failures parsing proto of type "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/g02;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/du1;->g()Lc/d/b/a/e/a/bu1;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->a(Lc/d/b/a/e/a/b62;)V

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bu1;->c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;

    move-result-object p1

    .line 3
    invoke-static {}, Lc/d/b/a/e/a/g02;->y()Lc/d/b/a/e/a/e02;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/du1;->a()Ljava/lang/String;

    move-result-object v1

    .line 4
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/g02;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/g02;->B(Lc/d/b/a/e/a/g02;Ljava/lang/String;)V

    .line 5
    invoke-interface {p1}, Lc/d/b/a/e/a/b62;->b()Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 6
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/g02;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/g02;->C(Lc/d/b/a/e/a/g02;Lc/d/b/a/e/a/x32;)V

    .line 7
    iget-object p1, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/du1;->b()Lc/d/b/a/e/a/f02;

    move-result-object p1

    .line 8
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/g02;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/g02;->D(Lc/d/b/a/e/a/g02;Lc/d/b/a/e/a/f02;)V

    .line 9
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/g02;
    :try_end_0
    .catch Lc/d/b/a/e/a/j52; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/security/GeneralSecurityException;

    const-string v1, "Unexpected proto"

    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKeyProtoT;)TPrimitiveT;"
        }
    .end annotation

    const-class v0, Ljava/lang/Void;

    iget-object v1, p0, Lc/d/b/a/e/a/au1;->b:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/du1;->d(Lc/d/b/a/e/a/b62;)V

    iget-object v0, p0, Lc/d/b/a/e/a/au1;->a:Lc/d/b/a/e/a/du1;

    iget-object v1, p0, Lc/d/b/a/e/a/au1;->b:Ljava/lang/Class;

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/du1;->e(Lc/d/b/a/e/a/b62;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Cannot create a primitive for Void"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
