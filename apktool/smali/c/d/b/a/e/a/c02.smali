.class public final Lc/d/b/a/e/a/c02;
.super Lc/d/b/a/e/a/x42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/x42<",
        "Lc/d/b/a/e/a/c02;",
        "Lc/d/b/a/e/a/a02;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# static fields
.field private static final zzf:Lc/d/b/a/e/a/c02;


# instance fields
.field private zzb:I

.field private zze:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/c02;

    invoke-direct {v0}, Lc/d/b/a/e/a/c02;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/c02;->zzf:Lc/d/b/a/e/a/c02;

    const-class v1, Lc/d/b/a/e/a/c02;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/x42;->t(Ljava/lang/Class;Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/x42;-><init>()V

    return-void
.end method

.method public static x()Lc/d/b/a/e/a/c02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/c02;->zzf:Lc/d/b/a/e/a/c02;

    return-object v0
.end method

.method public static synthetic y()Lc/d/b/a/e/a/c02;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/c02;->zzf:Lc/d/b/a/e/a/c02;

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

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/c02;->zzf:Lc/d/b/a/e/a/c02;

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/a02;

    invoke-direct {p1}, Lc/d/b/a/e/a/a02;-><init>()V

    return-object p1

    :cond_2
    new-instance p1, Lc/d/b/a/e/a/c02;

    invoke-direct {p1}, Lc/d/b/a/e/a/c02;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v0, "zzb"

    aput-object v0, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    sget-object p2, Lc/d/b/a/e/a/c02;->zzf:Lc/d/b/a/e/a/c02;

    .line 1
    new-instance p3, Lc/d/b/a/e/a/l62;

    const-string v0, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000c\u0002\u000b"

    invoke-direct {p3, p2, v0, p1}, Lc/d/b/a/e/a/l62;-><init>(Lc/d/b/a/e/a/b62;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p3

    .line 2
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final v()Lc/d/b/a/e/a/uz1;
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/c02;->zzb:I

    invoke-static {v0}, Lc/d/b/a/e/a/uz1;->d(I)Lc/d/b/a/e/a/uz1;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/uz1;->h:Lc/d/b/a/e/a/uz1;

    :cond_0
    return-object v0
.end method

.method public final w()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/c02;->zze:I

    return v0
.end method
