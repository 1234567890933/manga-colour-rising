.class public final Lc/d/b/a/e/a/z41;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/z41;",
        "Lc/d/b/a/e/a/z31;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzi:Lc/d/b/a/e/a/z41;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/x32;

.field private zzf:Lc/d/b/a/e/a/x32;

.field private zzg:Lc/d/b/a/e/a/x32;

.field private zzh:Lc/d/b/a/e/a/x32;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/z41;

    invoke-direct {v0}, Lc/d/b/a/e/a/z41;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    const-class v1, Lc/d/b/a/e/a/z41;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    sget-object v0, Lc/d/b/a/e/a/x32;->c:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/z41;->zze:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/z41;->zzf:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/z41;->zzg:Lc/d/b/a/e/a/x32;

    iput-object v0, p0, Lc/d/b/a/e/a/z41;->zzh:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static A()Lc/d/b/a/e/a/z31;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/z31;

    return-object v0
.end method

.method public static synthetic B()Lc/d/b/a/e/a/z41;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    return-object v0
.end method

.method public static synthetic C(Lc/d/b/a/e/a/z41;Lc/d/b/a/e/a/x32;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/z41;->zze:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static synthetic D(Lc/d/b/a/e/a/z41;Lc/d/b/a/e/a/x32;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/z41;->zzf:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static synthetic F(Lc/d/b/a/e/a/z41;Lc/d/b/a/e/a/x32;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/z41;->zzg:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static synthetic G(Lc/d/b/a/e/a/z41;Lc/d/b/a/e/a/x32;)V
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc/d/b/a/e/a/z41;->zzb:I

    iput-object p1, p0, Lc/d/b/a/e/a/z41;->zzh:Lc/d/b/a/e/a/x32;

    return-void
.end method

.method public static z([BLc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/z41;
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    .line 1
    array-length v1, p0

    const/4 v2, 0x0

    invoke-static {v0, p0, v2, v1, p1}, Lc/d/b/a/e/a/x42;->m(Lc/d/b/a/e/a/x42;[BIILc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    invoke-static {p0}, Lc/d/b/a/e/a/x42;->i(Lc/d/b/a/e/a/x42;)Lc/d/b/a/e/a/x42;

    .line 2
    check-cast p0, Lc/d/b/a/e/a/z41;

    return-object p0
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x5

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x0

    if-eq p1, v0, :cond_1

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/z31;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/z31;-><init>(Lc/d/b/a/e/a/xk0;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/z41;

    invoke-direct {p1}, Lc/d/b/a/e/a/z41;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v3, "zzb"

    aput-object v3, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v2

    const-string p2, "zzg"

    aput-object p2, p1, v1

    const-string p2, "zzh"

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/z41;->zzi:Lc/d/b/a/e/a/z41;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u100a\u0001\u0003\u100a\u0002\u0004\u100a\u0003"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/z41;->zze:Lc/d/b/a/e/a/x32;

    return-object v0
.end method

.method public final w()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/z41;->zzf:Lc/d/b/a/e/a/x32;

    return-object v0
.end method

.method public final x()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/z41;->zzg:Lc/d/b/a/e/a/x32;

    return-object v0
.end method

.method public final y()Lc/d/b/a/e/a/x32;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/z41;->zzh:Lc/d/b/a/e/a/x32;

    return-object v0
.end method
