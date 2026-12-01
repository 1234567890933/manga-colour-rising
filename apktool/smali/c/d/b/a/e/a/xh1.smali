.class public final Lc/d/b/a/e/a/xh1;
.super Lc/d/b/a/b/i/k/a;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/xh1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:[Lc/d/b/a/e/a/vh1;

.field public final c:Landroid/content/Context;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final d:I

.field public final e:Lc/d/b/a/e/a/vh1;

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:Ljava/lang/String;

.field public final j:I

.field public final k:I

.field public final l:[I

.field public final m:[I

.field public final n:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/yh1;

    invoke-direct {v0}, Lc/d/b/a/e/a/yh1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/xh1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIIILjava/lang/String;II)V
    .locals 5

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    invoke-static {}, Lc/d/b/a/e/a/vh1;->values()[Lc/d/b/a/e/a/vh1;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/xh1;->b:[Lc/d/b/a/e/a/vh1;

    const/4 v1, 0x3

    new-array v1, v1, [I

    .line 1
    fill-array-data v1, :array_0

    .line 2
    iput-object v1, p0, Lc/d/b/a/e/a/xh1;->l:[I

    const/4 v2, 0x1

    new-array v3, v2, [I

    const/4 v4, 0x0

    aput v2, v3, v4

    iput-object v3, p0, Lc/d/b/a/e/a/xh1;->m:[I

    const/4 v2, 0x0

    iput-object v2, p0, Lc/d/b/a/e/a/xh1;->c:Landroid/content/Context;

    iput p1, p0, Lc/d/b/a/e/a/xh1;->d:I

    aget-object p1, v0, p1

    iput-object p1, p0, Lc/d/b/a/e/a/xh1;->e:Lc/d/b/a/e/a/vh1;

    iput p2, p0, Lc/d/b/a/e/a/xh1;->f:I

    iput p3, p0, Lc/d/b/a/e/a/xh1;->g:I

    iput p4, p0, Lc/d/b/a/e/a/xh1;->h:I

    iput-object p5, p0, Lc/d/b/a/e/a/xh1;->i:Ljava/lang/String;

    iput p6, p0, Lc/d/b/a/e/a/xh1;->j:I

    aget p1, v1, p6

    iput p1, p0, Lc/d/b/a/e/a/xh1;->n:I

    iput p7, p0, Lc/d/b/a/e/a/xh1;->k:I

    aget p1, v3, p7

    return-void

    nop

    :array_0
    .array-data 4
        0x1
        0x2
        0x3
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/vh1;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    invoke-static {}, Lc/d/b/a/e/a/vh1;->values()[Lc/d/b/a/e/a/vh1;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/xh1;->b:[Lc/d/b/a/e/a/vh1;

    const/4 v0, 0x3

    new-array v1, v0, [I

    .line 3
    fill-array-data v1, :array_0

    .line 4
    iput-object v1, p0, Lc/d/b/a/e/a/xh1;->l:[I

    const/4 v1, 0x1

    new-array v2, v1, [I

    const/4 v3, 0x0

    aput v1, v2, v3

    iput-object v2, p0, Lc/d/b/a/e/a/xh1;->m:[I

    iput-object p1, p0, Lc/d/b/a/e/a/xh1;->c:Landroid/content/Context;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/xh1;->d:I

    iput-object p2, p0, Lc/d/b/a/e/a/xh1;->e:Lc/d/b/a/e/a/vh1;

    iput p3, p0, Lc/d/b/a/e/a/xh1;->f:I

    iput p4, p0, Lc/d/b/a/e/a/xh1;->g:I

    iput p5, p0, Lc/d/b/a/e/a/xh1;->h:I

    iput-object p6, p0, Lc/d/b/a/e/a/xh1;->i:Ljava/lang/String;

    const-string p1, "oldest"

    invoke-virtual {p1, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    move v0, v1

    goto :goto_1

    :cond_0
    const-string p1, "lru"

    invoke-virtual {p1, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const-string p1, "lfu"

    invoke-virtual {p1, p7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x2

    :goto_1
    iput v0, p0, Lc/d/b/a/e/a/xh1;->n:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/xh1;->j:I

    const-string p1, "onAdClosed"

    invoke-virtual {p1, p8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    iput v3, p0, Lc/d/b/a/e/a/xh1;->k:I

    return-void

    :array_0
    .array-data 4
        0x1
        0x2
        0x3
    .end array-data
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    const/16 p2, 0x4f45

    .line 1
    invoke-static {p1, p2}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result p2

    .line 2
    iget v0, p0, Lc/d/b/a/e/a/xh1;->d:I

    const v1, 0x40001

    .line 3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    iget v0, p0, Lc/d/b/a/e/a/xh1;->f:I

    const v1, 0x40002

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 8
    iget v0, p0, Lc/d/b/a/e/a/xh1;->g:I

    const v1, 0x40003

    .line 9
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    iget v0, p0, Lc/d/b/a/e/a/xh1;->h:I

    const v1, 0x40004

    .line 12
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v0, 0x5

    .line 14
    iget-object v1, p0, Lc/d/b/a/e/a/xh1;->i:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget v0, p0, Lc/d/b/a/e/a/xh1;->j:I

    const v1, 0x40006

    .line 15
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    iget v0, p0, Lc/d/b/a/e/a/xh1;->k:I

    const v1, 0x40007

    .line 18
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 20
    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
