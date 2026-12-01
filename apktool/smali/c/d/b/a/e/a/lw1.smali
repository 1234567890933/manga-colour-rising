.class public final Lc/d/b/a/e/a/lw1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/iz1;",
        "Lc/d/b/a/e/a/nz1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mw1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/iz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/iz1;->v()Lc/d/b/a/e/a/kz1;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/wh1;->O(Lc/d/b/a/e/a/kz1;)V

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/iz1;->w(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/iz1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lc/d/b/a/e/a/iz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/iz1;->v()Lc/d/b/a/e/a/kz1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/kz1;->v()Lc/d/b/a/e/a/sz1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/sz1;->v()Lc/d/b/a/e/a/tz1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->J0(Lc/d/b/a/e/a/tz1;)I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->g1(I)Ljava/security/spec/ECParameterSpec;

    move-result-object v0

    .line 1
    sget-object v1, Lc/d/b/a/e/a/f22;->h:Lc/d/b/a/e/a/f22;

    const-string v2, "EC"

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/f22;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/security/KeyPairGenerator;

    invoke-virtual {v1, v0}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;)V

    invoke-virtual {v1}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    move-result-object v1

    check-cast v1, Ljava/security/interfaces/ECPublicKey;

    invoke-virtual {v0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    move-result-object v0

    check-cast v0, Ljava/security/interfaces/ECPrivateKey;

    invoke-interface {v1}, Ljava/security/interfaces/ECPublicKey;->getW()Ljava/security/spec/ECPoint;

    move-result-object v1

    invoke-static {}, Lc/d/b/a/e/a/qz1;->A()Lc/d/b/a/e/a/pz1;

    move-result-object v2

    .line 3
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/qz1;

    invoke-static {v3}, Lc/d/b/a/e/a/qz1;->D(Lc/d/b/a/e/a/qz1;)V

    .line 4
    invoke-virtual {p1}, Lc/d/b/a/e/a/iz1;->v()Lc/d/b/a/e/a/kz1;

    move-result-object p1

    .line 5
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_1

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/qz1;

    invoke-static {v3, p1}, Lc/d/b/a/e/a/qz1;->F(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/kz1;)V

    .line 6
    invoke-virtual {v1}, Ljava/security/spec/ECPoint;->getAffineX()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 7
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/qz1;

    invoke-static {v3, p1}, Lc/d/b/a/e/a/qz1;->G(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/x32;)V

    .line 8
    invoke-virtual {v1}, Ljava/security/spec/ECPoint;->getAffineY()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 9
    iget-boolean v1, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_3

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v1, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/qz1;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/qz1;->H(Lc/d/b/a/e/a/qz1;Lc/d/b/a/e/a/x32;)V

    .line 10
    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/qz1;

    invoke-static {}, Lc/d/b/a/e/a/nz1;->z()Lc/d/b/a/e/a/mz1;

    move-result-object v1

    .line 11
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_4

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/nz1;

    invoke-static {v2}, Lc/d/b/a/e/a/nz1;->B(Lc/d/b/a/e/a/nz1;)V

    .line 12
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_5

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/nz1;

    invoke-static {v2, p1}, Lc/d/b/a/e/a/nz1;->C(Lc/d/b/a/e/a/nz1;Lc/d/b/a/e/a/qz1;)V

    .line 13
    invoke-interface {v0}, Ljava/security/interfaces/ECPrivateKey;->getS()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/x32;->C([B)Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 14
    iget-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_6

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_6
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/nz1;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/nz1;->D(Lc/d/b/a/e/a/nz1;Lc/d/b/a/e/a/x32;)V

    .line 15
    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/nz1;

    return-object p1
.end method
