.class public final Lc/d/b/a/e/a/d12;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/d12;",
        "Lc/d/b/a/e/a/c12;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzf:Lc/d/b/a/e/a/d12;


# instance fields
.field private zzb:I

.field private zze:Lc/d/b/a/e/a/f12;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/d12;

    invoke-direct {v0}, Lc/d/b/a/e/a/d12;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    const-class v1, Lc/d/b/a/e/a/d12;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    return-void
.end method

.method public static synthetic A(Lc/d/b/a/e/a/d12;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/d12;->zzb:I

    return-void
.end method

.method public static synthetic B(Lc/d/b/a/e/a/d12;Lc/d/b/a/e/a/f12;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lc/d/b/a/e/a/d12;->zze:Lc/d/b/a/e/a/f12;

    return-void
.end method

.method public static x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/d12;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    invoke-static {v0, p0, p1}, Lc/d/b/a/e/a/x42;->n(Lc/d/b/a/e/a/x42;Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/x42;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/d12;

    return-object p0
.end method

.method public static y()Lc/d/b/a/e/a/c12;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->o()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/c12;

    return-object v0
.end method

.method public static synthetic z()Lc/d/b/a/e/a/d12;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    return-object v0
.end method


# virtual methods
.method public final u(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x2

    if-eq p1, p3, :cond_3

    const/4 p2, 0x3

    if-eq p1, p2, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/c12;

    invoke-direct {p1, p3}, Lc/d/b/a/e/a/c12;-><init>(Lc/d/b/a/e/a/b12;)V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/d12;

    invoke-direct {p1}, Lc/d/b/a/e/a/d12;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v0, "zzb"

    aput-object v0, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/d12;->zzf:Lc/d/b/a/e/a/d12;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/d12;->zzb:I

    return v0
.end method

.method public final w()Lc/d/b/a/e/a/f12;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/d12;->zze:Lc/d/b/a/e/a/f12;

    if-nez v0, :cond_0

    invoke-static {}, Lc/d/b/a/e/a/f12;->y()Lc/d/b/a/e/a/f12;

    move-result-object v0

    :cond_0
    return-object v0
.end method
