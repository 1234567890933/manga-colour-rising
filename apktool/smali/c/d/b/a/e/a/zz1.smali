.class public final Lc/d/b/a/e/a/zz1;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/zz1;",
        "Lc/d/b/a/e/a/yz1;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzg:Lc/d/b/a/e/a/zz1;


# instance fields
.field private zzb:Lc/d/b/a/e/a/c02;

.field private zze:I

.field private zzf:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/zz1;

    invoke-direct {v0}, Lc/d/b/a/e/a/zz1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    const-class v1, Lc/d/b/a/e/a/zz1;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    return-void
.end method

.method public static x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/zz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    invoke-static {v0, p0, p1}, Lc/d/b/a/e/a/x42;->n(Lc/d/b/a/e/a/x42;Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/zz1;

    return-object p0
.end method

.method public static y()Lc/d/b/a/e/a/zz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    return-object v0
.end method

.method public static synthetic z()Lc/d/b/a/e/a/zz1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    return-object v0
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    if-eq p1, p3, :cond_2

    const/4 p2, 0x4

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/yz1;

    invoke-direct {p1}, Lc/d/b/a/e/a/yz1;-><init>()V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/zz1;

    invoke-direct {p1}, Lc/d/b/a/e/a/zz1;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v1, "zzb"

    aput-object v1, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v0

    sget-object p2, Lc/d/b/a/e/a/zz1;->zzg:Lc/d/b/a/e/a/zz1;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Lc/d/b/a/e/a/c02;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/zz1;->zzb:Lc/d/b/a/e/a/c02;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/c02;->x()Lc/d/b/a/e/a/c02;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final w()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/zz1;->zze:I

    return v0
.end method
