.class public final Lc/d/b/a/e/d/g1;
.super Lc/d/b/a/e/d/u4;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/e/d/g1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4<",
        "Lc/d/b/a/e/d/g1;",
        "Lc/d/b/a/e/d/g1$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# static fields
.field private static final zzg:Lc/d/b/a/e/d/g1;

.field private static volatile zzh:Lc/d/b/a/e/d/l6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/l6<",
            "Lc/d/b/a/e/d/g1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zzc:Lc/d/b/a/e/d/c5;

.field private zzd:Lc/d/b/a/e/d/c5;

.field private zze:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/z0;",
            ">;"
        }
    .end annotation
.end field

.field private zzf:Lc/d/b/a/e/d/b5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/b5<",
            "Lc/d/b/a/e/d/h1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/g1;

    invoke-direct {v0}, Lc/d/b/a/e/d/g1;-><init>()V

    sput-object v0, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    const-class v1, Lc/d/b/a/e/d/g1;

    invoke-static {v1, v0}, Lc/d/b/a/e/d/u4;->o(Ljava/lang/Class;Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/d/u4;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/d/s5;->e:Lc/d/b/a/e/d/s5;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    .line 3
    sget-object v0, Lc/d/b/a/e/d/o6;->e:Lc/d/b/a/e/d/o6;

    .line 4
    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    return-void
.end method

.method public static A(Lc/d/b/a/e/d/g1;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/d/o3;

    .line 2
    iget-boolean v1, v1, Lc/d/b/a/e/d/o3;->b:Z

    if-nez v1, :cond_0

    .line 3
    invoke-static {v0}, Lc/d/b/a/e/d/u4;->l(Lc/d/b/a/e/d/c5;)Lc/d/b/a/e/d/c5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    invoke-static {p1, p0}, Lc/d/b/a/e/d/l3;->f(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static C(Lc/d/b/a/e/d/g1;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/d/u4;->k(Lc/d/b/a/e/d/b5;)Lc/d/b/a/e/d/b5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    .line 2
    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-static {p1, p0}, Lc/d/b/a/e/d/l3;->f(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static E(Lc/d/b/a/e/d/g1;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/d/u4;->k(Lc/d/b/a/e/d/b5;)Lc/d/b/a/e/d/b5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    .line 2
    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-static {p1, p0}, Lc/d/b/a/e/d/l3;->f(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static J()Lc/d/b/a/e/d/g1$a;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/u4;->p()Lc/d/b/a/e/d/u4$b;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/g1$a;

    return-object v0
.end method

.method public static K()Lc/d/b/a/e/d/g1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    return-object v0
.end method

.method public static synthetic L()Lc/d/b/a/e/d/g1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    return-object v0
.end method

.method public static t(Lc/d/b/a/e/d/g1;)V
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Lc/d/b/a/e/d/s5;->e:Lc/d/b/a/e/d/s5;

    .line 3
    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    return-void
.end method

.method public static u(Lc/d/b/a/e/d/g1;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/d/u4;->k(Lc/d/b/a/e/d/b5;)Lc/d/b/a/e/d/b5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    .line 2
    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    return-void
.end method

.method public static v(Lc/d/b/a/e/d/g1;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/d/o3;

    .line 2
    iget-boolean v1, v1, Lc/d/b/a/e/d/o3;->b:Z

    if-nez v1, :cond_0

    .line 3
    invoke-static {v0}, Lc/d/b/a/e/d/u4;->l(Lc/d/b/a/e/d/c5;)Lc/d/b/a/e/d/c5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    invoke-static {p1, p0}, Lc/d/b/a/e/d/l3;->f(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static y(Lc/d/b/a/e/d/g1;)V
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Lc/d/b/a/e/d/s5;->e:Lc/d/b/a/e/d/s5;

    .line 3
    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    return-void
.end method

.method public static z(Lc/d/b/a/e/d/g1;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Lc/d/b/a/e/d/b5;->zza()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lc/d/b/a/e/d/u4;->k(Lc/d/b/a/e/d/b5;)Lc/d/b/a/e/d/b5;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    .line 2
    :cond_0
    iget-object p0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final B()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    return-object v0
.end method

.method public final D()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzd:Lc/d/b/a/e/d/c5;

    check-cast v0, Lc/d/b/a/e/d/s5;

    invoke-virtual {v0}, Lc/d/b/a/e/d/s5;->size()I

    move-result v0

    return v0
.end method

.method public final F()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/z0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    return-object v0
.end method

.method public final G()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final H()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/h1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    return-object v0
.end method

.method public final I()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final m(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object p2, Lc/d/b/a/e/d/k1;->a:[I

    const/4 p3, 0x1

    sub-int/2addr p1, p3

    aget p1, p2, p1

    const/4 p2, 0x0

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    return-object p2

    :pswitch_1
    invoke-static {p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_2
    sget-object p1, Lc/d/b/a/e/d/g1;->zzh:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_1

    const-class p2, Lc/d/b/a/e/d/g1;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lc/d/b/a/e/d/g1;->zzh:Lc/d/b/a/e/d/l6;

    if-nez p1, :cond_0

    new-instance p1, Lc/d/b/a/e/d/u4$a;

    sget-object p3, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    invoke-direct {p1, p3}, Lc/d/b/a/e/d/u4$a;-><init>(Lc/d/b/a/e/d/u4;)V

    sput-object p1, Lc/d/b/a/e/d/g1;->zzh:Lc/d/b/a/e/d/l6;

    :cond_0
    monitor-exit p2

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_0
    return-object p1

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    return-object p1

    :pswitch_4
    const/4 p1, 0x6

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const-string v0, "zzc"

    aput-object v0, p1, p2

    const-string p2, "zzd"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "zze"

    aput-object p3, p1, p2

    const/4 p2, 0x3

    const-class p3, Lc/d/b/a/e/d/z0;

    aput-object p3, p1, p2

    const/4 p2, 0x4

    const-string p3, "zzf"

    aput-object p3, p1, p2

    const/4 p2, 0x5

    const-class p3, Lc/d/b/a/e/d/h1;

    aput-object p3, p1, p2

    const-string p2, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b"

    sget-object p3, Lc/d/b/a/e/d/g1;->zzg:Lc/d/b/a/e/d/g1;

    .line 1
    new-instance v0, Lc/d/b/a/e/d/q6;

    invoke-direct {v0, p3, p2, p1}, Lc/d/b/a/e/d/q6;-><init>(Lc/d/b/a/e/d/e6;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0

    .line 2
    :pswitch_5
    new-instance p1, Lc/d/b/a/e/d/g1$a;

    invoke-direct {p1, p2}, Lc/d/b/a/e/d/g1$a;-><init>(Lc/d/b/a/e/d/k1;)V

    return-object p1

    :pswitch_6
    new-instance p1, Lc/d/b/a/e/d/g1;

    invoke-direct {p1}, Lc/d/b/a/e/d/g1;-><init>()V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final r(I)Lc/d/b/a/e/d/z0;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zze:Lc/d/b/a/e/d/b5;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/z0;

    return-object p1
.end method

.method public final s()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    return-object v0
.end method

.method public final w()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzc:Lc/d/b/a/e/d/c5;

    check-cast v0, Lc/d/b/a/e/d/s5;

    invoke-virtual {v0}, Lc/d/b/a/e/d/s5;->size()I

    move-result v0

    return v0
.end method

.method public final x(I)Lc/d/b/a/e/d/h1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/g1;->zzf:Lc/d/b/a/e/d/b5;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/h1;

    return-object p1
.end method
