.class public final Lc/d/b/a/e/a/gf;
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
            "Lc/d/b/a/e/a/gf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:I

.field public final d:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/hf;

    invoke-direct {v0}, Lc/d/b/a/e/a/hf;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/gf;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(III)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/gf;->b:I

    iput p2, p0, Lc/d/b/a/e/a/gf;->c:I

    iput p3, p0, Lc/d/b/a/e/a/gf;->d:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lc/d/b/a/e/a/gf;

    if-eqz v1, :cond_1

    check-cast p1, Lc/d/b/a/e/a/gf;

    iget v1, p1, Lc/d/b/a/e/a/gf;->d:I

    iget v2, p0, Lc/d/b/a/e/a/gf;->d:I

    if-ne v1, v2, :cond_1

    iget v1, p1, Lc/d/b/a/e/a/gf;->c:I

    iget v2, p0, Lc/d/b/a/e/a/gf;->c:I

    if-ne v1, v2, :cond_1

    iget p1, p1, Lc/d/b/a/e/a/gf;->b:I

    iget v1, p0, Lc/d/b/a/e/a/gf;->b:I

    if-ne p1, v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [I

    iget v1, p0, Lc/d/b/a/e/a/gf;->b:I

    const/4 v2, 0x0

    aput v1, v0, v2

    iget v1, p0, Lc/d/b/a/e/a/gf;->c:I

    const/4 v2, 0x1

    aput v1, v0, v2

    iget v1, p0, Lc/d/b/a/e/a/gf;->d:I

    const/4 v2, 0x2

    aput v1, v0, v2

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, Lc/d/b/a/e/a/gf;->b:I

    iget v1, p0, Lc/d/b/a/e/a/gf;->c:I

    iget v2, p0, Lc/d/b/a/e/a/gf;->d:I

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v4, 0x23

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    const/16 p2, 0x4f45

    .line 1
    invoke-static {p1, p2}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result p2

    .line 2
    iget v0, p0, Lc/d/b/a/e/a/gf;->b:I

    const v1, 0x40001

    .line 3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    iget v0, p0, Lc/d/b/a/e/a/gf;->c:I

    const v1, 0x40002

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 8
    iget v0, p0, Lc/d/b/a/e/a/gf;->d:I

    const v1, 0x40003

    .line 9
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
