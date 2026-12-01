.class public final enum Lb/s/f$c;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/s/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb/s/f$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lb/s/f$c;

.field public static final enum c:Lb/s/f$c;

.field public static final enum d:Lb/s/f$c;

.field public static final synthetic e:[Lb/s/f$c;


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    new-instance v0, Lb/s/f$c;

    const-string v1, "AUTOMATIC"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lb/s/f$c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lb/s/f$c;->b:Lb/s/f$c;

    new-instance v1, Lb/s/f$c;

    const-string v3, "TRUNCATE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lb/s/f$c;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lb/s/f$c;->c:Lb/s/f$c;

    new-instance v3, Lb/s/f$c;

    const-string v5, "WRITE_AHEAD_LOGGING"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lb/s/f$c;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lb/s/f$c;->d:Lb/s/f$c;

    const/4 v5, 0x3

    new-array v5, v5, [Lb/s/f$c;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lb/s/f$c;->e:[Lb/s/f$c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lb/s/f$c;
    .locals 1

    const-class v0, Lb/s/f$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lb/s/f$c;

    return-object p0
.end method

.method public static values()[Lb/s/f$c;
    .locals 1

    sget-object v0, Lb/s/f$c;->e:[Lb/s/f$c;

    invoke-virtual {v0}, [Lb/s/f$c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lb/s/f$c;

    return-object v0
.end method
