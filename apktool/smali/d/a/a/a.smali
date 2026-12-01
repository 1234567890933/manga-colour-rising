.class public final enum Ld/a/a/a;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld/a/a/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Ld/a/a/a;

.field public static final enum c:Ld/a/a/a;

.field public static final enum d:Ld/a/a/a;

.field public static final enum e:Ld/a/a/a;

.field public static final enum f:Ld/a/a/a;

.field public static final enum g:Ld/a/a/a;

.field public static final enum h:Ld/a/a/a;

.field public static final enum i:Ld/a/a/a;

.field public static final synthetic j:[Ld/a/a/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 16

    new-instance v0, Ld/a/a/a;

    const-string v1, "FLOAT32"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Ld/a/a/a;->b:Ld/a/a/a;

    new-instance v1, Ld/a/a/a;

    const-string v4, "INT32"

    const/4 v5, 0x2

    invoke-direct {v1, v4, v3, v5}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v1, Ld/a/a/a;->c:Ld/a/a/a;

    new-instance v4, Ld/a/a/a;

    const-string v6, "UINT8"

    const/4 v7, 0x3

    invoke-direct {v4, v6, v5, v7}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v4, Ld/a/a/a;->d:Ld/a/a/a;

    new-instance v6, Ld/a/a/a;

    const-string v8, "INT64"

    const/4 v9, 0x4

    invoke-direct {v6, v8, v7, v9}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v6, Ld/a/a/a;->e:Ld/a/a/a;

    new-instance v8, Ld/a/a/a;

    const-string v10, "STRING"

    const/4 v11, 0x5

    invoke-direct {v8, v10, v9, v11}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v8, Ld/a/a/a;->f:Ld/a/a/a;

    new-instance v10, Ld/a/a/a;

    const-string v12, "BOOL"

    const/4 v13, 0x6

    invoke-direct {v10, v12, v11, v13}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v10, Ld/a/a/a;->g:Ld/a/a/a;

    new-instance v12, Ld/a/a/a;

    const-string v14, "INT16"

    const/4 v15, 0x7

    invoke-direct {v12, v14, v13, v15}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v12, Ld/a/a/a;->h:Ld/a/a/a;

    new-instance v14, Ld/a/a/a;

    const-string v13, "INT8"

    const/16 v11, 0x9

    invoke-direct {v14, v13, v15, v11}, Ld/a/a/a;-><init>(Ljava/lang/String;II)V

    sput-object v14, Ld/a/a/a;->i:Ld/a/a/a;

    const/16 v11, 0x8

    new-array v11, v11, [Ld/a/a/a;

    aput-object v0, v11, v2

    aput-object v1, v11, v3

    aput-object v4, v11, v5

    aput-object v6, v11, v7

    aput-object v8, v11, v9

    const/4 v0, 0x5

    aput-object v10, v11, v0

    const/4 v0, 0x6

    aput-object v12, v11, v0

    aput-object v14, v11, v15

    sput-object v11, Ld/a/a/a;->j:[Ld/a/a/a;

    invoke-static {}, Ld/a/a/a;->values()[Ld/a/a/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ld/a/a/a;
    .locals 1

    const-class v0, Ld/a/a/a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ld/a/a/a;

    return-object p0
.end method

.method public static values()[Ld/a/a/a;
    .locals 1

    sget-object v0, Ld/a/a/a;->j:[Ld/a/a/a;

    invoke-virtual {v0}, [Ld/a/a/a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ld/a/a/a;

    return-object v0
.end method


# virtual methods
.method public d()I
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, -0x1

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "DataType error: DataType "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is not supported yet"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    return v1

    :pswitch_1
    const/16 v0, 0x8

    return v0

    :pswitch_2
    const/4 v0, 0x1

    return v0

    :pswitch_3
    const/4 v0, 0x2

    return v0

    :pswitch_4
    const/4 v0, 0x4

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method
